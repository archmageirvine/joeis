package irvine.oeis.a212;

import java.util.Comparator;
import java.util.PriorityQueue;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a013.A013929;

/**
 * A212174 Row n of table represents second signature of A013929(n): list of exponents &gt;= 2 in canonical prime factorization of A013929(n), in nonincreasing order.
 * @author Gregory Morse
 */
public class A212174 extends Sequence1 {

  private final A013929 mSeq = new A013929();
  private final PriorityQueue<Integer> mExponents = new PriorityQueue<>(Comparator.reverseOrder());

  @Override
  public Z next() {
    if (mExponents.isEmpty()) {
      final FactorSequence fs = Jaguar.factor(mSeq.next());
      for (final Z p : fs.toZArray()) {
        final int e = fs.getExponent(p);
        if (e > 1) {
          mExponents.add(e);
        }
      }
    }
    return Z.valueOf(mExponents.remove());
  }
}
