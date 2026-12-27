package irvine.oeis.a352;

import irvine.oeis.a056.A056040;
import irvine.oeis.a111.A111594;

/**
 * A352363 Triangle read by rows. The incomplete Bell transform of the swinging factorials A056040.
 * @author Gregory Morse
 */
public class A352363 extends A111594 {

  /** Construct the sequence. */
  public A352363() {
    super(0, new A056040());
  }
}
