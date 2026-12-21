package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A323350 Nonprime numbers &gt; 1 whose number of prime factors counted with multiplicity is a perfect square.
 * @author Gregory Morse
 */
public class A323350 extends FilterSequence {

  /** Construct the sequence. */
  public A323350() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (n.compareTo(Z.valueOf(1)) > 0) && (!n.abs().isProbablePrime()) && Functions.BIG_OMEGA.z(n).isSquare());
  }
}
