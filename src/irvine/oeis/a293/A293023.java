package irvine.oeis.a293;

import irvine.oeis.a000.A000129;
import irvine.oeis.a001.A001318;
import irvine.oeis.a192.A192225;

/**
 * A293023 Generalized pentagonal numbers that are also Pell numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A293023 extends A192225 {

  /** Construct the sequence. */
  public A293023() {
    super(0, 6, new A000129(), new A001318());
  }
}
