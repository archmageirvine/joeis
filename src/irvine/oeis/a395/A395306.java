package irvine.oeis.a395;

import irvine.oeis.a162.A162439;
import irvine.oeis.a333.A333256;

/**
 * A395306 Distinct values of A162439, in order of appearance, preceded by 0 and with offset 0.
 * @author Gregory Morse
 */
public class A395306 extends A162439 {

  /** Construct the sequence. */
  public A395306() {
    super(0, new A333256());
  }
}
