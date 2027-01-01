package irvine.oeis.a378;

import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A378639 a(n) = sum of all m such that phi(m) divides n, where phi is the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A378639 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A378639() {
    super(1, Z.ZERO, Z::add, (n, d) -> InverseEuler.inversePhi(d).stream().reduce(Z.ZERO, Z::add));
  }
}
