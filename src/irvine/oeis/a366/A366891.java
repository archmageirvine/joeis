package irvine.oeis.a366;

import irvine.oeis.a163.A163511;
import irvine.oeis.a206.A206787;
import irvine.oeis.a336.A336651;
import irvine.oeis.a365.A365425;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366891 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A365425(i) = A365425(j), A206787(A163511(i)) = A206787(A163511(j)) and A336651(A163511(n)) = A336651(A163511(j)) for all i, j &gt;= 0.
 * A206787(A163511(i)) = A206787(A163511(j)) and A336651(A163511(n)) = A336651(A163511(j)) for all i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A366891 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366891() {
    super(0, new A365425(), new SimpleTransformSequence(new A163511(), new A206787()::a),
      new SimpleTransformSequence(new A163511(), new A336651()::a));
  }
}
