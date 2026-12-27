package irvine.oeis.a063;

import irvine.oeis.UnionSequence;
import irvine.oeis.a016.A016825;

/**
 * A063949 Every number is the sum of 4 squares; these are the numbers n for which the first square can be taken to be any positive square &lt; n.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A063949 extends UnionSequence {

  /** Construct the sequence. */
  public A063949() {
    super(1, new A016825(), new A063950());
  }
}
