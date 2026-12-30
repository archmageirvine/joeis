package irvine.oeis.a138;

import irvine.oeis.a000.A000027;
import irvine.oeis.a014.A014601;
import irvine.oeis.a042.A042963;

/**
 * A138609 List the first term from A042963, then 2 terms from A014601 (starting from 3), 3 terms from A042963, 4 terms from A014601, etc.
 * @author Gregory Morse
 */
public class A138609 extends A138607 {

  /** Construct the sequence. */
  public A138609() {
    super(new A000027(), new A042963(), new A014601().skip());
  }
}
