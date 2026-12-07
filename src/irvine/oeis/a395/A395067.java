package irvine.oeis.a395;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A395067 Even powerful numbers that are not powers of squarefree numbers.
 * @author Gregory Morse
 */
public class A395067 extends FilterSequence {

  /** Construct the sequence. */
  public A395067() {
    super(1, new A001694(), n -> n.isEven() && PowerfulNumberUtils.nonuniformExponents(n));
  }
}
