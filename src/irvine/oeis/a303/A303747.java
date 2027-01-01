package irvine.oeis.a303;

import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;

/**
 * A303747 Totients t for which gcd({x: phi(x)=t}) equals the largest prime factor of each member of {x: phi(x)=t}.
 * @author Gregory Morse
 */
public class A303747 extends FilterSequence {

  /** Construct the sequence. */
  public A303747() {
    super(1, new A303746(), t -> InverseEuler.inversePhi(t).stream().reduce(Z.ZERO, Z::gcd).isProbablePrime());
  }
}
