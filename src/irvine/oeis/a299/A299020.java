package irvine.oeis.a299;

import irvine.math.z.FactorialFractions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A299020 a(n) is the maximum digit in the factorial base expansion of 1/n.
 * @author Gregory Morse
 */
public class A299020 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A299020() {
    super(1, new A001477().skip(1), n -> FactorialFractions.reciprocalDigits(n).stream().max(Z::compareTo).orElse(Z.ZERO));
  }
}
