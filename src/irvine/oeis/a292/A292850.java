package irvine.oeis.a292;

import irvine.oeis.a000.A000032;
import irvine.oeis.a085.A085787;
import irvine.oeis.a192.A192225;

/**
 * A292850 Lucas numbers that are also generalized heptagonal numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A292850 extends A192225 {

  /** Construct the sequence. */
  public A292850() {
    super(1, 4, new A000032().skip(1), new A085787());
  }
}
