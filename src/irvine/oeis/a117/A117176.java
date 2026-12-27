package irvine.oeis.a117;

import irvine.oeis.a000.A000027;
import irvine.oeis.transform.ShiftMoebiusTransform;

/**
 * A117176 The Inverse-Shift-Moebius transform of [1,2,3,4,...].
 * @author Gregory Morse
 */
public class A117176 extends ShiftMoebiusTransform {

  /** Construct the sequence. */
  public A117176() {
    super(new A000027(), true);
  }
}
