package irvine.oeis.a366;

import irvine.oeis.a163.A163511;
import irvine.oeis.a206.A206787;
import irvine.oeis.a336.A336651;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366881 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A206787(A163511(i)) = A206787(A163511(j)) and A336651(A163511(n)) = A336651(A163511(j)) for all i, j &gt;= 0.
 * A206787(A163511(j)) and A336651(A163511(n)) = A336651(A163511(j)) for all i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A366881 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366881() {
    super(0, new SimpleTransformSequence(new A163511(), new A206787()::a),
      new SimpleTransformSequence(new A163511(), new A336651()::a));
  }
}
