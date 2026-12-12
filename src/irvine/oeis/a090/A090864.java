package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.a085.A085141;
import irvine.oeis.a111.A111651;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A090864 Complement of generalized pentagonal numbers (A001318).
 * @author Gregory Morse
 */
public class A090864 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A090864() {
    super(1, (n, s) -> Z.valueOf(n).add(1).add(s[0].a(n - 1)).add(s[1].a(n)),
      source(0, new A085141()), source(1, new A111651()));
  }
}
