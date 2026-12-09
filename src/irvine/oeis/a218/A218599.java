package irvine.oeis.a218;

import irvine.oeis.a213.A213709;
import irvine.oeis.transform.BlockLengthTransform;

/**
 * A218599 After the first zero, integers from A213709(n)-1 to 0 followed by integers from A213709(n+1)-1 to 0, etc.
 * @author Gregory Morse
 */
public class A218599 extends BlockLengthTransform {

  /** Construct the sequence. */
  public A218599() {
    super(new A213709(), Mode.DECREASING);
  }
}
