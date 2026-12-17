package irvine.oeis.a347;

import irvine.oeis.Combiner;
import irvine.oeis.a001.A001055;

/**
 * A347456 Number of factorizations of n with alternating product &gt;= 1.
 * @author Gregory Morse
 */
public class A347456 extends Combiner {

  /** Construct the sequence. */
  public A347456() {
    super(1, new A001055(), new A347440(), SUBTRACT);
  }
}
