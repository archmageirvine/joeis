package irvine.oeis.a402;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A402151 Positions of first appearances in A402147. Indices k such that A402147(k) is different from A402147(j) for all j &lt; k, where A402147(n) counts non-1-based restricted growth permutations of prime indices of n.
 * @author Gregory Morse
 */
public class A402151 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A402151() {
    super(1, 1, new A402147(), new HashSet<Z>()::add);
  }
}
