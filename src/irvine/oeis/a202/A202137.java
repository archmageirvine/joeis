package irvine.oeis.a202;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A202137 Numbers k such that 24k + 1 is neither square nor prime.
 * @author Gregory Morse
 */
public class A202137 extends FilterSequence {

  /** Construct the sequence. */
  public A202137() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!n.multiply(24).add(1).abs().isProbablePrime()) && (!n.multiply(24).add(1).isSquare()));
  }
}
