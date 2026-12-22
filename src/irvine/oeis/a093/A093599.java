package irvine.oeis.a093;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A093599 Composite numbers having an odd number of prime factors, all of which are distinct.
 * @author Gregory Morse
 */
public class A093599 extends FilterSequence {

  /** Construct the sequence. */
  public A093599() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.MOBIUS.z(n).equals(Z.valueOf(-1)) && (!n.isProbablePrime()));
  }
}
