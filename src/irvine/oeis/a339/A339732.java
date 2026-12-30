package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A339732 Let G be the undirected graph with nodes {g_k, k &gt; 0} such that for any k &gt; 0, g_k is connected to g_{k+1} and g_{A064413(k)} is connected to g_{A064413(k+1)}; a(n) is the number of nodes at distance n from g_1.
 * @author Gregory Morse
 */
public class A339732 extends Sequence0 {

  private A339731.Search mSearch;

  @Override
  public Z next() {
    if (mSearch == null) {
      mSearch = new A339731.Search(1);
      return Z.ONE;
    }
    return Z.valueOf(mSearch.advance());
  }
}
