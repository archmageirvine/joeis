package irvine.oeis.a388;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a240.A240979;

/**
 * A388007 a(n) = Sum_{j=1..A066272(n)} (A066417(n) mod d_j), where d_j are the antidivisors of n.
 * @author Gregory Morse
 */
public class A388007 extends LambdaSequence {

  /** Construct the sequence. */
  public A388007() {
    super(1, n -> {
      final List<Z> anti = A240979.antiDivisors(n);
      Z sum = Z.ZERO;
      for (final Z d : anti) {
        sum = sum.add(d);
      }
      Z res = Z.ZERO;
      for (final Z d : anti) {
        res = res.add(sum.mod(d));
      }
      return res;
    });
  }
}
