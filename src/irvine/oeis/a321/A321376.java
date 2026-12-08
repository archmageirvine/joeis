package irvine.oeis.a321;

import irvine.oeis.WeightedBinomialProductSequence;

/**
 * A321376 Expansion of Product_{1 &lt; i &lt;= j &lt;= k} (1 - x^(i*j*k)).
 * @author Gregory Morse
 */
public class A321376 extends WeightedBinomialProductSequence {

  /** Construct the sequence. */
  public A321376() {
    super(k -> -triples(k), false);
  }
}
