package irvine.oeis.a253;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A253771 First differences of A253770.
 * @author Gregory Morse
 */
public class A253771 extends DifferenceSequence {

  /** Construct the sequence. */
  public A253771() {
    super(0, new PrependSequence(new A253770(), 0));
  }
}
