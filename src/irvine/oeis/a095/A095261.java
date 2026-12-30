package irvine.oeis.a095;

import irvine.oeis.NestedSequence;

/**
 * A095261 A095259(A095259(n)).
 * @author Gregory Morse
 */
public class A095261 extends NestedSequence {

  /** Construct the sequence. */
  public A095261() {
    super(1, new A095259(), new A095259());
  }
}
