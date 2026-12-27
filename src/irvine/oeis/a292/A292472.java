package irvine.oeis.a292;

import irvine.oeis.a000.A000045;
import irvine.oeis.a085.A085787;
import irvine.oeis.a192.A192225;

/**
 * A292472 Generalized heptagonal numbers that are also Fibonacci numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A292472 extends A192225 {

  /** Construct the sequence. */
  public A292472() {
    super(1, 5, new A000045(), new A085787());
  }
}
