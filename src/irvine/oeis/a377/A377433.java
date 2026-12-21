package irvine.oeis.a377;

import irvine.oeis.a000.A000040;
import irvine.oeis.a007.A007916;
import irvine.oeis.transform.IntervalCountSequence;

/**
 * A377433 Number of non-perfect-powers x in the range prime(n) &lt; x &lt; prime(n+1).
 * @author Gregory Morse
 */
public class A377433 extends IntervalCountSequence {

  /** Construct the sequence. */
  public A377433() {
    super(1, new A000040(), new A007916(), false);
  }
}
