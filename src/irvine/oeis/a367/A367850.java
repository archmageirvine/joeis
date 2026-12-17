package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367850 Total sum of the block maxima minus the block minima over all partitions of [n].
 * @author Georg Fischer
 */
public class A367850 extends EgfSequence {

  /** Construct the sequence. */
  public A367850() {
    super(0, "(((x-(2*x^0))*exp((((2*x)+exp(x))-1)))+(((2*x)+1)*exp(((x+exp(x))-1))))+exp((exp(x)-1))");
  }
}
