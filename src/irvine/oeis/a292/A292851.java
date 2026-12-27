package irvine.oeis.a292;

import irvine.oeis.a000.A000045;
import irvine.oeis.a001.A001082;
import irvine.oeis.a192.A192225;

/**
 * A292851 Fibonacci numbers that are also generalized octagonal numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A292851 extends A192225 {

  /** Construct the sequence. */
  public A292851() {
    super(0, 6, new A000045(), new A001082());
  }
}
