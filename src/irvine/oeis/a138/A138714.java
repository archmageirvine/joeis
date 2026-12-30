package irvine.oeis.a138;

import irvine.oeis.a001.A001113;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138714 Add 1, modulo 10, to the decimal expansion of e, A001113.
 * @author Gregory Morse
 */
public class A138714 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138714() {
    super(1, new A001113(), d -> d.add(1).modZ(10));
  }
}
