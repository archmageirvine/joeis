package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a246.A246655;

/**
 * A005525 Maximum number of rational points on a curve of genus 2 over GF(q), where q = A246655(n) is the n-th prime power &gt; 1.
 * @author Gregory Morse
 */
public class A005525 extends Sequence1 {

  private final A246655 mPowers = new A246655();

  @Override
  public Z next() {
    final Z q = mPowers.next();
    final Z fourQ = q.multiply(4);
    final Z t = fourQ.sqrt();
    final Z bound = q.add(t.multiply2()).add(1);
    // Serre's genus 2 bound, following Robin Visser's Sage program.
    if (q.isSquare()) {
      if (q.equals(Z.FOUR)) {
        return bound.subtract(3);
      }
      return q.equals(Z.NINE) ? bound.subtract(2) : bound;
    }
    if (t.gcd(q).isOne() && !q.subtract(1).isSquare() && !fourQ.subtract(3).isSquare() && !fourQ.subtract(7).isSquare()) {
      return bound;
    }
    // Test 4 sqrt(q) > (2t - 1) + sqrt(5) by squaring twice.
    final Z s = t.multiply2().subtract(1).square();
    final Z d = fourQ.multiply(4).subtract(s).subtract(5);
    return bound.subtract(d.signum() > 0 && d.square().compareTo(s.multiply(20)) > 0 ? 1 : 2);
  }
}
