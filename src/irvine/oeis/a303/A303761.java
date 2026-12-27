package irvine.oeis.a303;

import irvine.oeis.a019.A019565;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A303761 Divisor-or-multiple permutation of squarefree numbers: a(0) = 1, and for n &gt;= 1, a(n) is either the least divisor of a(n-1) not already present, or (if all divisors already used), a(n) is obtained by iterating the map x -&gt; x*A053669(x), starting from x = a(n-1), until x is found which is not already present in the sequence.
 * @author Gregory Morse
 */
public class A303761 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A303761() {
    super(0, new A303765(), new A019565()::a);
  }
}
