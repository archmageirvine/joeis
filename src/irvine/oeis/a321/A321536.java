package irvine.oeis.a321;

import irvine.oeis.a001.A001477;
import irvine.oeis.base.DigitRunEditSequence;

/**
 * A321536 Write n in base 10, lengthen all the runs of successive identical digits by 1.
 * @author Gregory Morse
 */
public class A321536 extends DigitRunEditSequence {

  /** Construct the sequence. */
  public A321536() {
    super(0, new A001477(), 10, (d, k) -> String.valueOf(d).repeat(k + 1));
  }
}
