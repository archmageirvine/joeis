package irvine.oeis.a254;

import irvine.oeis.InverseSequence;

/**
 * A254617 Least positive integer m such that A254574(m) = n.
 * @author Gregory Morse
 */
public class A254617 extends InverseSequence {

  /** Construct the sequence. */
  public A254617() {
    super(1, 1, new A254574().skip(1), 1);
  }
}
