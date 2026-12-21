package irvine.oeis.a309;

import irvine.oeis.BijectiveNumeration;
import irvine.oeis.a000.A000079;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A309908 a(n) is 2^n represented in bijective base-9 numeration.
 * @author Gregory Morse
 */
public class A309908 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A309908() {
    super(0, new A000079(), v -> BijectiveNumeration.encode(v, 9));
  }
}
