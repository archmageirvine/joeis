package irvine.oeis.a186;

import irvine.oeis.PrependSequence;
import irvine.oeis.a100.A100982;

/**
 * A186009 Length of Collatz dropping time patterns in A186008.
 * @author Gregory Morse
 */
public class A186009 extends PrependSequence {

  /** Construct the sequence. */
  public A186009() {
    super(1, new A100982(), 1);
  }
}
