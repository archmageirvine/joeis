package irvine.oeis.a243;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003963;
import irvine.oeis.a241.A241909;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A243504 Product of parts of integer partitions as ordered by the table A241918: a(n) = Product_{i=A203623(n-1)+2..A203623(n)+1} A241918(i).
 * @author Gregory Morse
 */
public class A243504 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A243504() {
    super(1, DirectSequence.create(new A003963()), new A241909());
  }
}
