package irvine.oeis.a322;

import irvine.math.graph.RegularHypergraphs;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A322706 Regular triangle read by rows where T(n,k) is the number of k-regular k-uniform hypergraphs spanning n vertices.
 * @author Gregory Morse
 */
public class A322706 extends LambdaTriangle {

  /** Construct the sequence. */
  public A322706() {
    this(true);
  }

  /**
   * Construct the sequence.
   * @param useCache use precomputed results for slow cells
   */
  public A322706(final boolean useCache) {
    super(1, 1, 1, (n, k) -> {
      // There are n edges. Complementing each edge exchanges k and n-k.
      final int d = Math.min(k, n - k);
      if (d == 0) {
        return n == 1 ? Z.ONE : Z.ZERO;
      }
      if (useCache) {
        if (n == 17 && d == 8) {
          return new Z("8090926854185336135450693315676212357365257357600");
        }
        if (n == 18 && d == 8) {
          return new Z("56705893315144201866675115284772136509121643951639388426");
        }
        if (n == 18 && d == 9) {
          return new Z("341405637006463185496100398313005729029730972957743638980");
        }
        if (n == 19 && d == 8) {
          return new Z("563585250336791053634506449563799370249347063380798361614089668");
        }
        if (n == 19 && d == 9) {
          return new Z("21005857344969032459705868000723693371787348704747119710233880900");
        }
      }
      return new RegularHypergraphs(d, d).regular(n, d);
    });
  }
}
