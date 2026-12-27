package irvine.oeis.a238;

import irvine.oeis.a237.A237685;

/**
 * A238003 Number of partitions of n not having depth 1; see Comments.
 * @author Gregory Morse
 */
public class A238003 extends A237685 {

  /** Construct the sequence. */
  public A238003() {
    super(d -> d != 1);
  }
}
