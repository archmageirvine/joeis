package irvine.oeis.a112;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A112051 a(1)=1, a(n) = first index i (&gt; a(n-1)), where A112046(i) gets a value distinct from any values A112046(1)..A112046(a(n-1)).
 * A112046(1)..A112046(a(n-1)).
 * @author Gregory Morse
 */
public class A112051 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A112051() {
    super(1, 1, new A112049(), new HashSet<Z>()::add);
  }
}
