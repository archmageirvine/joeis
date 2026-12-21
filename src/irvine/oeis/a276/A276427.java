package irvine.oeis.a276;

import irvine.oeis.MarkedPartMultiplicity;

/**
 * A276427 Irregular triangle read by rows: T(n,k) = number of partitions of n having k distinct parts i of multiplicity i; n &gt;= 0, 0 &lt;= k &lt;= A394247(n).
 * @author Gregory Morse
 */
public class A276427 extends MarkedPartMultiplicity {

  /** Construct the sequence. */
  public A276427() {
    super(0, Mode.ROWS);
  }
}
