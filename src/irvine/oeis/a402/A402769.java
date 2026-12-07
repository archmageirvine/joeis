package irvine.oeis.a402;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a001.A001694;
import irvine.oeis.a025.A025487;

/**
 * A402769 Powerful numbers that are not products of primorials.
 * @author Gregory Morse
 */
public class A402769 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A402769() {
    super(1, new A001694(), new A025487());
  }
}
