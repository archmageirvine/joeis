package irvine.oeis;

import irvine.oeis.a296.A296425;
import irvine.oeis.a296.A296427;
import irvine.oeis.a296.A296452;
import irvine.oeis.a296.A296469;
import irvine.oeis.a297.A297012;
import irvine.oeis.a297.A297013;
import junit.framework.TestCase;

/**
 * Check the certified decimal expansions and the public real-constant interface.
 * @author Gregory Morse
 */
public class ComplementaryRatioSumSequenceTest extends TestCase {

  private static void check(final Sequence seq, final String digits) {
    for (int k = 0; k < digits.length(); ++k) {
      assertEquals(digits.charAt(k) - '0', seq.next().intValueExact());
    }
  }

  public void testRatioSums() {
    check(new A296425(), "1497632714485630412411689");
    check(new A296427(), "74865982388611751508304");
    check(new A296469(), "3870236079795959323282052");
    check(new A297012(), "2518439346012623900896837");
    assertEquals("3.8702360798", new A296469().getCR().toString(10));
  }

  public void testLimitingPowerRatios() {
    check(new A296452(), "35929549255583184090216");
    check(new A297013(), "91940198642926967583132");
    assertEquals("35.9295492556", new A296452().getCR().toString(10));
    assertEquals("0.9194019864", new A297013().getCR().toString(10));
  }
}
