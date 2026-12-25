package irvine.oeis.a231;

import irvine.math.function.Functions;
import irvine.oeis.transform.FactorialBaseRestrictedDigitsSequence;

/**
 * A231716 Numbers with restricted residue set factorial base representation: numbers n which can be formed as a sum n = du*u! + ... + d2*2! + d1*1!, where each di is in range 1..i and gcd(di,i+1)=1.
 * @author Gregory Morse
 */
public class A231716 extends FactorialBaseRestrictedDigitsSequence {

  /** Construct the sequence. */
  public A231716() {
    super(1, false, (d, k) -> Functions.GCD.l(d[k], d.length - k + 1L) == 1);
  }
}
