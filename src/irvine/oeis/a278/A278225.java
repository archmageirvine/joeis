package irvine.oeis.a278;

import irvine.oeis.a046.A046523;
import irvine.oeis.a275.A275725;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278225 Filter-sequence for factorial base (cycles in A060117/A060118-permutations): Least number with the same prime signature as A275725.
 * @author Gregory Morse
 */
public class A278225 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278225() {
    super(0, new A046523(), new A275725());
  }
}
