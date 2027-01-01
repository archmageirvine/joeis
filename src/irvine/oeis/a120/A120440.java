package irvine.oeis.a120;

import irvine.oeis.a001.A001359;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A120440 Nearest integer to twin-prime pair averages divided by 10.
 * @author Gregory Morse
 */
public class A120440 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A120440() {
    super(1, new A001359(), k -> k.add(6).divide(10));
  }
}
