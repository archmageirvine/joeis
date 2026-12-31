package irvine.oeis.a235;

import irvine.math.z.Z;

/**
 * A235201 Self-inverse and multiplicative permutation of integers: a(0)=0, a(1)=1, a(2)=2, a(3)=4 and a(4)=3, a(p_i) = p_{a(i)} for primes with index i &gt; 2, and for composites &gt; 4, a(u * v) = a(u) * a(v) for u, v &gt; 0.
 * @author Gregory Morse
 */
public class A235201 extends A235200 {

  /** Construct the sequence. */
  public A235201() {
    super(Z.THREE, 1, Z.TWO, 2, 0);
  }
}
