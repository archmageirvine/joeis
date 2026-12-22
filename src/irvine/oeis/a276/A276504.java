package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A276504 Numbers n such that phi(n) = phi(n+11), with Euler's totient function phi = A000010.
 * @author Gregory Morse
 */
public class A276504 extends FilterSequence {

  /** Construct the sequence. */
  public A276504() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).equals(Functions.PHI.z(n.add(11))));
  }
}
