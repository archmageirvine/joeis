package irvine.oeis.a089;

import irvine.oeis.a000.A000796;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A089250 Add 2 (mod 10) to each decimal digit of Pi.
 * @author Gregory Morse
 */
public class A089250 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A089250() {
    super(1, new A000796(), d -> d.add(2).modZ(10));
  }
}
