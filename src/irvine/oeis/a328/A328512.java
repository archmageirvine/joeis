package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.HeinzComponents;
import irvine.oeis.LambdaSequence;

/**
 * A328512 Number of distinct connected components of the multiset of multisets with MM-number n.
 * @author Gregory Morse
 */
public class A328512 extends LambdaSequence {

  /** Construct the sequence. */
  public A328512() {
    super(1, n -> Z.valueOf(HeinzComponents.components(n, 0).stream().distinct().count()));
  }
}
