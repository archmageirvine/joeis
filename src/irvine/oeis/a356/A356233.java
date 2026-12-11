package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A356233 Number of integer factorizations of n into gapless numbers (A066311).
 * @author Gregory Morse
 */
public class A356233 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A356233() {
    super(n -> Functions.PRIME_PI.l(Functions.GPF.z(n))
        - Functions.PRIME_PI.l(Functions.LPF.z(n)) + 1 == Functions.OMEGA.l(n), false);
  }
}
