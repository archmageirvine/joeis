package irvine.oeis.a224;

import irvine.oeis.DirectSequence;
import irvine.oeis.a001.A001113;
import irvine.oeis.a073.A073327;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A224359 The decimal expansion of e, spelled in English, and each digit summed where A=1, B=2, ..., Z=26.
 * @author Gregory Morse
 */
public class A224359 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A224359() {
    super(1, DirectSequence.create(new A073327()), new A001113());
  }
}
