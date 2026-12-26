package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A402795 Number of mutually visible pairs of buildings in the lexicographically earliest n-building skyline (row n of A402788) where each building of height h sees exactly h other buildings in total to its left and right.
 * @author Roman Anishchenko
 * @author Sean A. Irvine
 */
public class A402795 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A402795() {
    super(1, new A402789(), Z::divide2);
  }
}
