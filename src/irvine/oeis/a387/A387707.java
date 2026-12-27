package irvine.oeis.a387;

import irvine.oeis.DirectSequence;
import irvine.oeis.a023.A023196;
import irvine.oeis.a337.A337345;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A387707 a(n) = A337345(A023196(n)), where A337345 is the number of divisors d of n for which A003961(d) &gt; 2*d, and A023196 lists the nondeficient numbers, numbers k such that sigma(k) &gt;= 2*k.
 * @author Gregory Morse
 */
public class A387707 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A387707() {
    super(1, new A023196(), DirectSequence.create(1, new A337345())::a);
  }
}
