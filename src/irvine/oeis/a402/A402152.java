package irvine.oeis.a402;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A402152 Positions of first appearances in A402146. Indices k such that A402146(k) is different from A402146(j) for all j &lt; k, where A402146(n) counts 1-based restricted growth permutations of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A402152 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A402152() {
    super(0, 1, new A402146(), new HashSet<Z>()::add);
  }
}
