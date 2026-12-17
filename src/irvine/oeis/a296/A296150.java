package irvine.oeis.a296;

import irvine.math.z.ZUtils;
import irvine.oeis.HeinzWords;

/**
 * A296150 Triangle whose n-th row is the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A296150 extends HeinzWords {

  /** Construct the sequence. */
  public A296150() {
    super(1, p -> ZUtils.toZ(p));
  }
}
