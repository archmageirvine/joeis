package irvine.oeis.a323;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A323021 A way to generate a minimal generating set of (Z/nZ)* whose elements are multiplicatively independent for every n: row n lists the elements of S(n), where S(n) is defined in the comment section. Here (Z/nZ)* is the multiplicative group of integers modulo n.
 * @author Gregory Morse
 */
public class A323021 extends AbstractSequence {

  private Z mModulus = Z.TWO;
  private Iterator<Z> mRow = Collections.emptyIterator();

  /** Construct the sequence. */
  public A323021() {
    super(3);
  }

  private Z lift(final Z modulus, final Z component, final Z generator) {
    final Z other = modulus.divide(component);
    return generator.subtract(1).multiply(other.modInverse(component)).mod(component).multiply(other).add(1);
  }

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mModulus = mModulus.add(1);
      final FactorSequence fs = Jaguar.factor(mModulus);
      final TreeSet<Z> generators = new TreeSet<>();
      for (final Z p : fs.toZArray()) {
        final int e = fs.getExponent(p);
        final Z q = p.pow(e);
        if (!Z.TWO.equals(p)) {
          generators.add(lift(mModulus, q, Functions.LEAST_PRIMITIVE_ROOT.z(q)));
        } else if (e >= 2) {
          generators.add(lift(mModulus, q, q.subtract(1)));
          if (e >= 3) {
            generators.add(lift(mModulus, q, Z.valueOf(5)));
          }
        }
      }
      mRow = generators.iterator();
    }
    return mRow.next();
  }
}
