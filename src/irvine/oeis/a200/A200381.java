package irvine.oeis.a200;

import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000032;
import irvine.oeis.closure.MultiplicativeClosureSequence;

/**
 * A200381 Products of Lucas numbers.
 * @author Gregory Morse
 */
public class A200381 extends MultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A200381() {
    super(1, new PrependSequence(new A000032().skip(2), 2));
  }
}
