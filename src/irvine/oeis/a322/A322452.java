package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A322452 Number of factorizations of n into factors &gt; 1 not including any prime powers.
 * @author Gregory Morse
 */
public class A322452 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A322452() {
    super(n -> Functions.OMEGA.i(n) > 1, false);
  }
}
