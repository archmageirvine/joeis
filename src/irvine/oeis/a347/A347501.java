package irvine.oeis.a347;

import irvine.oeis.gf.EgfSequence;

/**
 * A347501 Number of dominating sets in the n-alkane graph.
 * @author Georg Fischer
 */
public class A347501 extends EgfSequence {

  /** Construct the sequence. */
  public A347501() {
    super(1, "(81*exp(5*x)+20*x-81)/25");
  }
}
