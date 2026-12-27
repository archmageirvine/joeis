package irvine.oeis.a117;

import irvine.oeis.a000.A000079;
import irvine.oeis.transform.ShiftMoebiusTransform;

/**
 * A117177 The Shift-Moebius transform of powers of 2.
 * @author Gregory Morse
 */
public class A117177 extends ShiftMoebiusTransform {

  /** Construct the sequence. */
  public A117177() {
    super(new A000079(), false);
  }
}
